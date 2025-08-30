package com.example.batch;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;

public class BatchLauncher {
    public static void main(String[] args) throws Exception {
        ClassPathXmlApplicationContext ctx =
                new ClassPathXmlApplicationContext("spring-batch-context.xml");

        JobLauncher jobLauncher = ctx.getBean(JobLauncher.class);
        Job job = ctx.getBean("xmlToJsonJob", Job.class);

        JobParametersBuilder builder = new JobParametersBuilder();
        builder.addString("inputFile", (args.length>0)? args[0] : "input/sample.xml");
        builder.addString("outputFile", (args.length>1)? args[1] : "output/result.json");
        builder.addLong("run.id", System.currentTimeMillis());

        jobLauncher.run(job, builder.toJobParameters());
        ctx.close();
    }
}
