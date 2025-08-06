# GDrive Link Generator

A server-side Fabric mod for Minecraft 1.20.1 that converts Google Drive share links into direct download links.

## Features

- **Simple Command**: `/gdrive <link>` - Convert any Google Drive share link to a direct download link
- **Server-Side Only**: No client installation required - works with vanilla Minecraft clients
- **Multiple Link Formats**: Supports various Google Drive URL formats
- **Instant Results**: Get direct download links immediately in chat
- **Error Handling**: Clear feedback for invalid or malformed links

## Usage

### Command Syntax
```
/gdrive <google_drive_link>
```

### Examples
```
/gdrive https://drive.google.com/file/d/1ABC123XYZ/view?usp=sharing
/gdrive https://drive.google.com/open?id=1ABC123XYZ
/gdrive drive.google.com/file/d/1ABC123XYZ/view
```

### Output
The command will respond with:
```
✅ Enlace directo generado: https://drive.google.com/uc?export=download&id=1ABC123XYZ
```

## Supported Link Formats

The mod can extract file IDs from these Google Drive URL formats:
- `https://drive.google.com/file/d/FILE_ID/view?usp=sharing`
- `https://drive.google.com/open?id=FILE_ID`
- `http://drive.google.com/file/d/FILE_ID/view`
- `www.drive.google.com/file/d/FILE_ID/view`
- `drive.google.com/file/d/FILE_ID/view` (without protocol)

## Installation

### Server Requirements
- Minecraft 1.20.1
- Fabric Loader 0.16.14+
- Java 17+

### Required Mods
1. **Fabric API** - Download from [Modrinth](https://modrinth.com/mod/fabric-api) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/fabric-api)
2. **Fabric Language Kotlin** - Download from [Modrinth](https://modrinth.com/mod/fabric-language-kotlin) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/fabric-language-kotlin)
   - **Important**: Version 1.13.4+kotlin.2.2.0 or compatible

### Installation Steps
1. Download the latest release of `gdrive-1.0.0.jar`
2. Download `fabric-api` for Minecraft 1.20.1
3. Download `fabric-language-kotlin` (version 1.13.4+kotlin.2.2.0 or compatible)
4. Place all three JAR files in your server's `mods/` folder:
   ```
   mods/
   ├── fabric-api-X.X.X+1.20.1.jar
   ├── fabric-language-kotlin-1.13.4+kotlin.2.2.0.jar
   └── gdrive-1.0.0.jar
   ```
5. Start or restart your server
6. The `/gdrive` command will be available to all players

### Common Installation Issues

#### "fabric-language-kotlin not found" Error
```
Error: Mod 'GDrive Link Generator' (gdrive) 1.0.0 needs any version of fabric-language-kotlin, which is missing!
```
**Solution**: Download and install `fabric-language-kotlin` in your server's `mods/` folder.

## Development

### Building from Source

#### Prerequisites
- Java 21 (for building)
- Git

#### Build Steps
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd gdrivemod
   ```

2. Set Java 21 as JAVA_HOME:
   ```bash
   export JAVA_HOME=/path/to/java-21
   ```

3. Build the mod:
   ```bash
   ./gradlew build
   ```

4. Find the built JAR in `build/libs/gdrive-1.0.0.jar`

### Project Structure
- **Language**: Kotlin
- **Main Class**: `gdrivemodzap.Gdrivemod`
- **Command Implementation**: Uses Fabric Command API v2
- **Environment**: Server-side only

## Technical Details

### How It Works
1. Player executes `/gdrive <link>`
2. Mod extracts the file ID using regex pattern matching
3. Generates direct download URL: `https://drive.google.com/uc?export=download&id=FILE_ID`
4. Sends the result back to the player in chat

### Regex Pattern
The mod uses this regex to extract file IDs:
```regex
(?:https?://)?(?:www\.)?drive\.google\.com/(?:file/d/|open\?id=)([a-zA-Z0-9_-]+)
```

### Permissions
- **Command Permission**: Level 0 (all players can use the command)
- **No OP Required**: Any player on the server can use `/gdrive`

## Compatibility

- **Minecraft Version**: 1.20.1
- **Fabric Loader**: 0.16.14+
- **Server Java Version**: 17+
- **Client Requirements**: None (vanilla clients work)
- **Other Mods**: Compatible with most server-side mods

## License

This project is licensed under the CC0 1.0 Universal License - see the [LICENSE](LICENSE) file for details.

## Contributing

Feel free to submit issues, fork the repository, and create pull requests for any improvements.

## Changelog

### Version 1.0.0
- Initial release
- `/gdrive` command implementation
- Support for multiple Google Drive URL formats
- Server-side only functionality
- Regex-based file ID extraction
- Chat feedback with colored messages