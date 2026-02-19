# No funny numbers plugin

A very simple Paper plugin that automatically mutes any player for 30 minutes
if send the message "67" to chat. There will be no more shenanigans.

This plugin could in theory be customised to run any command on any trigger
message but the default behaviour solves what seems like the most pressing
issue at the time of writing.

## What it does

- Triggers only when the entire message equals the configured trigger-message 
(default trigger is "67")
- Runs the configured command as console
- Can optionally cancel (hide) the triggering chat message

## Requirements

- Java 17
- Paper 1.19.2
