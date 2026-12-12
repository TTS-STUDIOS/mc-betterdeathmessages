package com.ttsstudio.betterdeathmessages.listener;

import com.ttsstudio.betterdeathmessages.lastwords.LastWordsCache;
import com.ttsstudio.sdk.compat.Chat;
import org.bukkit.entity.Player;

import java.util.Collection;

public class ChatCaptureListener implements Chat.PublicMessageHandler {

    private final LastWordsCache cache;

    public ChatCaptureListener(LastWordsCache cache) {
        this.cache = cache;
    }

    @Override
    public void onPublicMessage(Player sender, String plainText) {
        cache.put(sender.getUniqueId(), plainText);
    }

    static boolean isPublic(Collection<?> viewers, Collection<?> online) {
        return Chat.isPublic(viewers, online);
    }
}
