package org.example.shared;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IClientCallback extends Remote {
    void onLeaderboardUpdate(String leaderboard) throws RemoteException;
}