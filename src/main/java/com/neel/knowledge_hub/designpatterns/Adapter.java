package com.neel.knowledge_hub.designpatterns;

public class Adapter {
    
    public interface Existing {
        void existingFeatures();
    }

    public class ExistingClass implements Existing {

        @Override
        public void existingFeatures() {
            System.out.println("Existing Features");
        }
        
    }

    public interface NewOne {
        void newFeatures();
    }

    public class NewClass implements NewOne {

        @Override
        public void newFeatures() {
            System.out.println("New Features");
        }
        
    }

    //client understand only newOne but existingFeatures should be added to newFeatures
    //We need a class which implements newOne and combines existingFeatures and newFeatures

    public class AdaptExistingToNewOne implements NewOne{
        Existing existing = new ExistingClass();

        @Override
        public void newFeatures() {
            existing.existingFeatures();
            
        }
    }

}
