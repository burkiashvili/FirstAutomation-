package Firstautotest;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;

public class auto {
 @Test
    public  void autoTest(){

    open("https://www.facebook.com/r.php?entry_point=login");
     Configuration.browserSize ="1920x1080";
     $("[name='firstname']").setValue("Davit");
     $("[name='lastname']").setValue("Burkiashvili");

     $("[id='month']").selectOption("May");
     $("[id='day']").selectOption("2");
     $("[id='year']").selectOption("1997");


     $("[value='-1']").click();
     $("#preferred_pronoun").shouldBe(Condition.visible);
     $("#custom_gender").shouldBe(Condition.visible);



     $("input[id='sex'][value='2']").click();


     $("[name='reg_email__']").setValue("burkiashvilidato@gmail.com");
     $("[name='reg_passwd__']").setValue("test12345678");





    }
}


