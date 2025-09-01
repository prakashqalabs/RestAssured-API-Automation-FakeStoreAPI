package payloads;

import pojo.Address;
import pojo.Geolocation;
import pojo.Name;
import pojo.User;

import static payloads.Payloads.faker;

public class UserPayload {

    public static User userPayload(){
/*
{
    id:20,
    email:String,
    username:String,
    password:String,
    name:{
        firstname:String,
        lastname:String
        },
    address:{
    city:String,
    street:String,
    number:Number,
    zipcode:String,
    geolocation:{
        lat:String,
        long:String
        }
    },
    phone:String
}
 */

//        name
        String firstname = faker.name().firstName();
        String lastname = faker.name().lastName();
        Name name = new Name(firstname,lastname);

//        location
        String latitude = faker.address().latitude();
        String longitude = faker.address().longitude() ;
        Geolocation geolocation = new Geolocation(latitude,longitude);

//        Address

        String city = faker.address().city();
        String street = faker.address().streetName();
        int number = faker.number().randomDigit();
        String zipcode = faker.address().zipCode();

        Address address =new Address(city,street,number,zipcode,geolocation);

//        Finally creating our User Payload

        String username = faker.name().username();
        String email = faker.internet().emailAddress();
        String password = faker.internet().password();
        String phoneno = faker.phoneNumber().cellPhone();

        return new User(email, username, password, name, address ,phoneno);
    }
}
