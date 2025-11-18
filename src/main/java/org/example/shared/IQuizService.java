package org.example.shared;

import java.rmi.Remote;
import java.rmi.RemoteException;


public interface IQuizService extends Remote {
    String getRandomQuestion() throws RemoteException;
    String submitAnswer(String studentName, String answer) throws RemoteException;

    // Combined authentication + callback registration
    String authenticateStudent(String studentName, IClientCallback callback) throws RemoteException;
}