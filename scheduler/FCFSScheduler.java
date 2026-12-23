/*
 * Name: Yasrib Yasir Farook
 * Course: COSC 461
 * Assignment: Simple Scheduler Simulation
 */
package scheduler;

/**
 * <p>Title: FCFSScheduler</p>
 * <p>Description: Component of the simulate operating system that encapsulates FCFS job scheduling.</p>
 * <p>Copyright: Copyright (c) 2015, 2004</p>
 * <p>Company: </p>
 * @author Matt Evett
 * @version 2.0
 */

import java.util.concurrent.ConcurrentLinkedQueue;

public class FCFSScheduler extends Scheduler {

  private final ConcurrentLinkedQueue<Job> readyQ = new ConcurrentLinkedQueue<Job>();
  private boolean submissionsFinished = false;

  public synchronized void add(Job job) {
    readyQ.add(job);
    System.out.printf("%s submitted to the readyQ%n", job.getNameOf());
    notifyAll();
  }

  public synchronized void remove(Job job) {
    readyQ.remove(job);
  }

  public synchronized boolean hasJobsQueued() {
    return !readyQ.isEmpty();
  }

  public synchronized void finishSubmissions() {
    submissionsFinished = true;
    notifyAll();
  }
    
 
  /**
   * If the ready queue is empty, return false.
   * Otherwise, start the next job in the queue, returning true.  If the queue is empty
   * return false.
   * Make the next job in the ready queue run. You should probably
   * invoke Thread.start() on it.
   */
  public boolean makeRun()
  {
	  Job job = readyQ.poll();
	  if (job == null) return false;
	  currentlyRunningJob = job;
	  System.out.printf("%s begins running%n", job.getNameOf());
	  job.start();
	  return true;
  }
  
  /**
   * blockTilThereIsAJob()  Invoked by OS simulator when it wants to get a new Job to
   * run.  Will block if the ready queue is empty until a Job is added to the queue.
   */
  public  void  blockTilThereIsAJob() {
	  if (hasRunningJob()) 
		  return;
	  synchronized (this) {
	    while (readyQ.isEmpty() && !submissionsFinished) {
	      try {
	        wait();
	      } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	        return;
	      }
	    }
	  }
  }
}
  

