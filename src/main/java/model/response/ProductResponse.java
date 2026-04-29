package model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductResponse {

    private List<Product> data;

    public List<Product> getData() {
        return data;
    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Product {
        private String id;
        private int project_id;
        private ProductDetails data;

        public String getId() { return id; }
        public int getProject_id() { return project_id; }
        public ProductDetails getData() { return data; }
    }

    public static class ProductDetails {
        private String name;
        private double price;
        private String category;
        private boolean in_stock;

        public String getName() { return name; }
        public double getPrice() { return price; }
        public String getCategory() { return category; }
        public boolean isIn_stock() { return in_stock; }
    }
}