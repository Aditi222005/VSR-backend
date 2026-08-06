package com.studyroom.backend.livekit.service;

import org.springframework.stereotype.Service;

import com.studyroom.backend.livekit.config.LiveKitProperties;
import com.studyroom.backend.livekit.dto.LiveKitTokenResponse;
import io.livekit.server.AccessToken;
import io.livekit.server.CanPublish;
import io.livekit.server.CanSubscribe;
import io.livekit.server.RoomJoin;
import io.livekit.server.RoomName;
import io.livekit.server.VideoGrant;

@Service
public class LiveKitTokenService {

    private final LiveKitProperties properties;

    public LiveKitTokenService(
            LiveKitProperties properties) {

        this.properties = properties;
    }
    public LiveKitTokenResponse generateToken(
            String username,
            String roomName) {

        

        AccessToken token = new AccessToken(
                properties.getApiKey(),
                properties.getApiSecret()
        );

        token.setIdentity(username);
        token.setName(username);

        token.addGrants(
        		new RoomJoin(true),
        		new RoomName(roomName),
        		new CanPublish(true),
        		new CanSubscribe(true));

        String jwt = token.toJwt();

        return new LiveKitTokenResponse(
                jwt,
                properties.getUrl()
        );

    }
}