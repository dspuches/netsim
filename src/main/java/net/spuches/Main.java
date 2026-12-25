package net.spuches;

import lombok.extern.slf4j.Slf4j;
import net.spuches.core.Simulation;

@Slf4j
public class Main {
    public static void main(String[] args) {
        log.info("Hi from main");
        Simulation simulation = new Simulation();
    }
}