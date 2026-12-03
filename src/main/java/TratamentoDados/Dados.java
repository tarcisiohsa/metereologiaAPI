package TratamentoDados;

import java.util.ArrayList;

public class Dados {
    private String id;
    private String name;
    private String latitude;
    private String longitude;
    private String elevation;
    private String feature_code;
    private String country_code;
    private String admin1_id;
    private String admin2_id;
    private String timezone;
    private String population;
    private String country_id;
    private String country;
    private String admin1;
    private String admin2;

    public String getLatitude(){
        return this.latitude;
    }

    public String getLongitude(){
        return this.longitude;
    }

    @Override
    public String toString() {
        return this.latitude+" , "+this.longitude;
    }
}
