package io.github.quiltservertools.blockbotapi.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.network.chat.Component;

import java.util.List;

public interface ChannelChatMessageEvent {
    Event<ChannelChatMessageEvent> EVENT = EventFactory.createArrayBacked(ChannelChatMessageEvent.class, (listeners) -> (channel, messages) -> {
        for (ChannelChatMessageEvent listener : listeners) {
            listener.message(channel, messages);
        }
    });

    void message(String channel, List<Component> messages);
}
