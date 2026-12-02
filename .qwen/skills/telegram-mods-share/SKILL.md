---
name: telegram-mods-share
description: Send Google Drive mod links to a Telegram contact (default @SIP_09) via Telegram Web in the browser. Use when the user asks to send/share an updated mods link or Google Drive file link to @SIP_09 or another Telegram contact.
---

# Telegram Mods Share

Send a Google Drive link (default: updated mods archive) to a Telegram contact from the user's own account using Telegram Web (`https://web.telegram.org/k/`) via the `browser` subagent.

## Saved Defaults

- **Default Telegram contact**: `@SIP_09` (direct chat URL: `https://web.telegram.org/k/#@SIP_09`)
- **Default Google Drive file**: `servermod_mods.zip`
  - File ID: `1v8W17jTEoZZ4HbdLBL-Bl-Y8j_xxqQ3d`
  - Link: `https://drive.google.com/file/d/1v8W17jTEoZZ4HbdLBL-Bl-Y8j_xxqQ3d/view?usp=drivesdk`

If the user specifies a different contact, file/folder name, or Drive URL in their request, use those instead of the defaults.

## Safety Rules

- **Never send a Telegram message proactively.** Only send when the user explicitly asks to send the message/link in the current turn.
- **Verify the target chat before sending.** Confirm the opened chat username or contact title matches `@SIP_09` (or the requested contact).
- **Follow `gdrive` sharing rules.** Check `gdrive readonly permissions <FILE_ID>` first; never run `gdrive mutate share --type anyone` unless the user explicitly asks to open public link access for a file that is not already shared.

## Workflow

### 1. Resolve and verify the Google Drive link

Initialize `gdrive` if needed in the current session, then verify the target file and URL:

```powershell
gdrive readonly info 1v8W17jTEoZZ4HbdLBL-Bl-Y8j_xxqQ3d
gdrive readonly url 1v8W17jTEoZZ4HbdLBL-Bl-Y8j_xxqQ3d
gdrive readonly permissions 1v8W17jTEoZZ4HbdLBL-Bl-Y8j_xxqQ3d
```

- If the user mentions a newer or different file on Drive, search with `gdrive readonly recent --max 15` or `gdrive readonly search --name-contains "..."`.
- If the user asks to upload or replace the archive on Google Drive first, follow the `gdrive` skill (`gdrive mutate update <FILE_ID> <local_path>` keeps the same file ID, link, and permissions).

### 2. Send the link via Telegram Web (`browser` subagent)

Delegate to the `browser` subagent (`Model: "flash"`), or resume an existing Telegram Web `browser` subagent in the conversation with `send_message`:

1. Open `https://web.telegram.org/k/#@SIP_09` (or open `https://web.telegram.org/k/` and search for the requested contact).
2. If Telegram Web shows a login / QR code screen, pause and ask the user to sign in, then resume the same `browser` subagent with `send_message`.
3. Verify the active chat matches `@SIP_09` (or the user's requested contact).
4. Enter and send the message containing the verified Google Drive link (and any short text requested by the user, e.g. `Обновлённые моды: <URL>`).
5. Verify completion against `BROWSER_HOST_FACTS` before reporting back to the user.
