#include <stdio.h>
#include <stdlib.h>
#include <signal.h>
#include <unistd.h>

// Global variable to count signal triggers
volatile sig_atomic_t signal_count = 0;


void handle_sigint(int sig) { 
    if(sig== SIGINT){
        if(signal_count==2){
            printf("Process terminated \n");
            exit(0);
        }else{
            signal_count++;
            printf("Process is still running . You need to press ctrl C %d more times \n",3-signal_count);
            fflush(stdout);
        }
    }
 }

int main() {
   
    signal(SIGINT,handle_sigint);
    printf("Program running (PID: %d). Try pressing Ctrl+C...\n", getpid());

    while (1) {
        sleep(1);
    }

    return 0;
}