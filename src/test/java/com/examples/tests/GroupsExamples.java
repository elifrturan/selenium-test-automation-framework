package com.examples.tests;

import org.testng.annotations.Test;

public class GroupsExamples {
    @Test(groups = "Duman")
    public void test01() {
        System.out.println("yalnızca duman testi için çalışır.");
    }

    @Test(groups = {"Regresyon","Duman"})
    public void test02() {
        System.out.println("yalnızca regresyon testi için çalışır.");
    }

    @Test(groups = "Duman")
    public void test03() {
        System.out.println("yalnızca duman testi için çalışır.");
    }

    @Test(groups = "Entegrasyon")
    public void test04() {
        System.out.println("yalnızca entegrasyon testi için çalışır.");
    }
}
