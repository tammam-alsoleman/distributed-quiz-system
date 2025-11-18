package org.example.shared;

import java.rmi.Remote;
import java.rmi.RemoteException;


public interface IQuizService extends Remote {

    public String getRandomQuestion() throws RemoteException;

    public String submitAnswer(String studentName, String answer) throws RemoteException;

    public String getLeaderboard() throws RemoteException;

    public String authenticateStudent(String studentName) throws RemoteException;
}