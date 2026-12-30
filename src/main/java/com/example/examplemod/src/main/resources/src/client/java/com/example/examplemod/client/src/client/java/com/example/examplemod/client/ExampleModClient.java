package com.example.examplemod.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleModClient implements ClientModInitializer {

private static final Logger LOGGER =
        LoggerFactory.getLogger("examplemod");

@Override
public void onInitializeClient() {
    LOGGER.info("Example Mod client initialized!");
}

}
