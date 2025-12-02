package com.langchain4j.practice.structured_output;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.model.chat.Capability;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;

import static dev.langchain4j.model.chat.request.ResponseFormat.JSON;

public class PojoExample {
    public record Person(@JsonProperty("name") String name, @JsonProperty("age")int age, @JsonProperty("address") Address address, @JsonProperty("jobDetails") JobDetails jobDetails){
       /* @Override
        public String toString(){
            return "Name: " + name + ", Age: " + age + ", Address: [" + address.street() + ", " + address.city() + ", " + address.zipCode() + "]"+", Job Details: [" + jobDetails.title() + ", " + jobDetails.company() + ", " + jobDetails.location() + ", " + jobDetails.salary() + "]";
        }*/
    }
    public record Address(@JsonProperty("street")String street,@JsonProperty("city") String city, @JsonProperty("zipCode") String zipCode){}

    /*static class Person{
        String name;
        int age;
        Address address;

        public Person() {
        }

        public Person(String name, int age, Address address) {
            this.name = name;
            this.age = age;
            this.address = address;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public Address getAddress() {
            return address;
        }

        public void setAddress(Address address) {
            this.address = address;
        }
        @Override
        public String toString(){
            return "Name: " + name + ", Age: " + age + ", Address: [" + address.street + ", " + address.city + ", " + address.zipCode + "]";
        }
    }
    static class Address{
        String street;
        String city;
        String zipCode;

        public Address() {
        }

        public Address(String street, String city, String zipCode) {
            this.street = street;
            this.city = city;
            this.zipCode = zipCode;
        }

        public String getStreet() {
            return street;
        }

        public void setStreet(String street) {
            this.street = street;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getZipCode() {
            return zipCode;
        }

        public void setZipCode(String zipCode) {
            this.zipCode = zipCode;
        }
    }*/

    interface PersonInfoExtractor{
        @UserMessage("Extract the information about a person from the following text and calculate the age if it contains date of year: {{it}}")
        Person extractPersonInfo(String text);
    }

    public static void main(String[] args) throws JsonProcessingException {
        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .supportedCapabilities(Capability.RESPONSE_FORMAT_JSON_SCHEMA)
                .responseFormat(JSON)//JSON response format
                .build();
        PersonInfoExtractor extractor = AiServices.builder(PersonInfoExtractor.class)
                .chatModel(model)
                .build();
        String text = "In 2000, amidst the fading echoes of Independence Day,\n" +
                "            a child named John arrived under the calm evening sky.\n" +
                "            This newborn, bearing the surname Doe, marked the start of a new journey.\n" +
                "            He was welcomed into the world at 345 Whispering Pines Avenue\n" +
                "            a quaint street nestled in the heart of Springfield\n" +
                "            an abode that echoed with the gentle hum of suburban dreams and aspirations. currently he is 25 years old."
                + " He works as a Software Engineer at Tech Solutions in New York with a salary of 120000 USD per annum.";
        Person person = extractor.extractPersonInfo(text);
        ObjectMapper mapper = new ObjectMapper();
        // Print pure JSON (no extra prefix)
        System.out.println(mapper.writeValueAsString(person));
    }
}
