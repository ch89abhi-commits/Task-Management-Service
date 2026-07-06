package com.example.Logging;

import org.flywaydb.core.api.callback.Callback;
import org.flywaydb.core.api.callback.Context;
import org.flywaydb.core.api.callback.Event;
 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

 


public class FlywayLogging implements Callback {

    private static final Logger log =
            LoggerFactory.getLogger(FlywayLogging.class);

    private String datasource;

   public FlywayLogging(String source){
        this.datasource=source;

    }

    @Override
    public boolean supports(Event event, Context context) {
        return true;
    }

    @Override
    public boolean canHandleInTransaction(Event event, Context context) {
        return true;
    }
 

    @Override
    public String getCallbackName() {
        return "flyway-logging-callback-" + datasource;
    }


   @Override
public void handle(Event event, Context context) {
    if (event == Event.BEFORE_MIGRATE) {
        log.info("Migration started ",datasource);
    }

    if (event == Event.AFTER_MIGRATE) {
        log.info("Migration completed ",datasource );
    }

    if (event == Event.AFTER_EACH_MIGRATE) {
        log.info("One migration file completed ",datasource);
    }

    if (event == Event.AFTER_MIGRATE_ERROR) {
        log.error("Migration failed for ",datasource);
    }
}
    
    
}
