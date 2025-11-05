package com.senla.spark.mapper;

import com.senla.spark.model.Data;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.time.OffsetDateTime;

@Component
public class DataMapper implements Serializable {
    private final String SPLITERATOR = ";";

    public Data getDataFromString(String row) {
        String[] tokens = row.split(SPLITERATOR);

        Data data = new Data();

        data.setMonth(tokens[0]);
        data.setCountry(tokens[1]);
        data.setCode(tokens[2]);
        data.setValue(Float.parseFloat(tokens[3]));
        data.setNetto(tokens[4]);
        data.setQuantity(tokens[5]);
        data.setRegion(tokens[6]);
        data.setDistrict(tokens[7]);
        data.setDirection_eng(tokens[8]);
        data.setMeasure_eng(tokens[9]);
        data.setLoad_date(OffsetDateTime.parse(tokens[10]));

        return data;
    }
}
