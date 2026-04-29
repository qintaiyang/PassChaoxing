# Decompiled Source Code

> Decompiled from Chaoxing APK using jadx 1.5.2
> 10,000+ Java files across 300+ packages

## Directory Structure

| Directory | Description |
|-----------|-------------|
| `sources/` | Original decompiled Java (obfuscated class names) |
| `readable/` | Key files renamed for human readability |
| `MAPPING.md` | Complete class name → functionality mapping |

## Readable Source Files

The `readable/` directory contains copies of the most important source files renamed for understandability:

| Directory | Contents |
|-----------|----------|
| `base/` | Base URL / Domain constants |
| `api/` | Retrofit API interfaces |
| `crypto/` | Encryption / hashing / signing utilities |
| `routing/` | Retrofit client configuration |
| `util/` | General utilities |
| `course/` | Course-specific helpers |

## Key Files

See [MAPPING.md](MAPPING.md) for the complete obfuscated→readable mapping table.

## Retrofit Annotation System

The app uses custom Retrofit annotations for API routing:

| Annotation | HTTP Method | Base URL |
|-----------|-------------|----------|
| `@InterfaceC40242f` | GET | `mooc1-api.chaoxing.com` |
| `@InterfaceC40251o` | POST | `mobilelearn.chaoxing.com` |
| `@InterfaceC40239c` | @Field | — |
| `@InterfaceC40256t` | @Query | — |
| `@InterfaceC40240d` | @Body | — |
| `@InterfaceC40241e` | @FormUrlEncoded | — |

## Base URL Constants

Defined in `readable/base/BaseUrlConstants.java` (original: `C40267b.java`):

| Field | Domain |
|-------|--------|
| `f146614d` | `mooc1-api.chaoxing.com` |
| `f146621k` | `mobilelearn.chaoxing.com` |
| `f146618h` | `detect.chaoxing.com` |
| `f146617g` | `passport2-api.chaoxing.com` |
| `f146622l` | `x.chaoxing.com` |
| `f146629s` | `mooc2-ans.chaoxing.com` |
| `f146630t` | `stat2-ans.chaoxing.com` |
| `f146613c` | `robot.chaoxing.com` |
| `f146625o` | `study-api.chaoxing.com` |
| `f146611a` | `mooc.chaoxing.com` |
