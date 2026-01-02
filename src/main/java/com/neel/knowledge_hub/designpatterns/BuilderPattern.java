package com.neel.knowledge_hub.designpatterns;

import java.util.LinkedList;

public class BuilderPattern {
    String age;
    String name;
    String city;
    String street;

    public String getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public BuilderPattern(Builder builder) {
            this.age  = builder.age;
            this.name = builder.name;
            this.city = builder.city;
            this.street = builder.street;
        }
    
        public static Builder builder() {
            return new Builder();
        }
    
        public static class Builder {
            String age;
            String name;
            String city;
            String street;
    
            public Builder name(String name) {
                this.name = name;
                return this;
            }
    
            public Builder city(String city) {
                this.city = city;
                return this;
            }
    
            public Builder street(String street) {
                this.street = street;
                return this;
            }
    
            public Builder age(String age) {
                this.age = age;
                return this;
            }
    
            public BuilderPattern build() {
                return new BuilderPattern(this);
        }
    }

    public static void main(String[] args) {
        BuilderPattern bp  = BuilderPattern.builder().age("10").name("name").build();
        System.out.println(bp.getAge());
    }
}
