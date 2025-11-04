package com.senla.spark.service;

import com.senla.spark.config.ValueConfig;
import com.senla.spark.mapper.DataMapper;
import com.senla.spark.model.Data;
import org.apache.spark.api.java.JavaSparkContext;
import org.apache.spark.api.java.function.PairFunction;
import org.springframework.stereotype.Service;
import scala.Tuple2;

import java.util.List;

@Service
public class SparkService {
    private final JavaSparkContext javaSparkContext;
    private final ValueConfig valueConfig;
    private final DataMapper dataMapper;

    public SparkService(JavaSparkContext javaSparkContext, ValueConfig valueConfig, DataMapper dataMapper) {
        this.javaSparkContext = javaSparkContext;
        this.valueConfig = valueConfig;
        this.dataMapper = dataMapper;
    }

    public Long getCountRecords() {
        var data = javaSparkContext.textFile(valueConfig.getPath());

        return data.count();
    }

    public List<Tuple2<String, Long>> getCountByMonth() {
        var data = javaSparkContext.textFile(valueConfig.getPath());

        return data
                .map(dataMapper::getDataFromString)
                .mapToPair((PairFunction<Data, String, Long>) d -> new Tuple2<>(d.getMonth(), 1L))
                .reduceByKey(Long::sum)
                .collect();
    }

    public List<String> getRecordsByMonth(String month) {
        var data = javaSparkContext.textFile(valueConfig.getPath());

        return data.map(dataMapper::getDataFromString)
                .filter(elem -> elem.getMonth().equals(month))
                .map(Data::toString)
                .top(15);
    }
}
