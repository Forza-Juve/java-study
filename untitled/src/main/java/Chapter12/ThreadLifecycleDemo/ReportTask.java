package Chapter12.ThreadLifecycleDemo;

public class ReportTask implements Runnable{
    private String reportName;
    private int totalSteps;

    public ReportTask(String reportName, int totalSteps){}

    public void run(){
        System.out.printf("reportName%s,totalSteps%d",reportName,totalSteps);
    }


}
