package com.examly.springapp.service;

import com.examly.springapp.model.SocialConnection;
import com.examly.springapp.repository.SocialConnectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialConnectionService {

    private final SocialConnectionRepository socialConnectionRepository;

    public SocialConnectionService(SocialConnectionRepository socialConnectionRepository) {
        this.socialConnectionRepository = socialConnectionRepository;
    }

    public List<SocialConnection> getConnectionsForUser(Long userId) {
        return socialConnectionRepository.findByUserId(userId);
    }

    public List<SocialConnection> getIncomingRequests(Long userId) {
        return socialConnectionRepository.findByFriendId(userId);
    }

    public SocialConnection sendRequest(SocialConnection connection) {
        if (connection.getUser().getId().equals(connection.getFriend().getId())) {
            throw new IllegalArgumentException("Cannot send a connection request to yourself");
        }
        connection.setStatus(SocialConnection.Status.PENDING);
        return socialConnectionRepository.save(connection);
    }

    public SocialConnection respondToRequest(Long id, SocialConnection.Status status) {
        SocialConnection connection = socialConnectionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Connection request not found"));

        if (status != SocialConnection.Status.ACCEPTED && status != SocialConnection.Status.DECLINED) {
            throw new IllegalArgumentException("Response must be ACCEPTED or DECLINED");
        }

        connection.setStatus(status);
        return socialConnectionRepository.save(connection);
    }

    public void removeConnection(Long id) {
        if (!socialConnectionRepository.existsById(id)) {
            throw new IllegalArgumentException("Connection not found");
        }
        socialConnectionRepository.deleteById(id);
    }
}
