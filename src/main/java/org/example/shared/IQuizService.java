package org.example.shared;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IQuizService extends Remote {

    void login(String name, IClientCallback clientCallback) throws RemoteException;

    String getQuestion() throws RemoteException;

    String submitAnswer(String name, String questionText, String answer) throws RemoteException;
}