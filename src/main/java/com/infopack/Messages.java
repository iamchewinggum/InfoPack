package com.infopack;

public class Messages {


    //no constructor
    /*
    com.infopack.Messages(){}
     */
    final private String Dontworry = "dont worry your info is save with us" +
            "one you are done with using our web application\n" + " all information is deleted, nothing is saved";
    final private String thankyou = "Thank you for using us :)\n";
    final private String hi = "hello :) welcome to com.infopack.InfoPack! \n"+"com.infopack.InfoPack was made so that you could have all of your family info\n"+" on a single or couple of pages to allow anyone to fill out forms easier,\n"+" by having all the information needed to fill our forms, \n"+ "helping out kids,teens,and adults fill out forms." ;





    final private String AboutInfoPack = "Info pack was created to help store information" +
            "to make it easier to fill out forms" +
            "no senstive infomation is stored"+
            "you keep all your information on the device you are using"+
            "at the end of your experince you will recive a pdf of information"+
            "and a jason file of your info, if you wish to update some information about"+
            "a family memeber"+
            "Thank you for using InfoPack :)";







    //getters
    public String get_hiMessage(){
        return hi;
    }
    public String get_Thankyou(){
        return thankyou;
    }
    public String get_Dontworry(){
        return Dontworry;
    }
    public String get_AboutInfoPack(){
        return AboutInfoPack;
    }
}
