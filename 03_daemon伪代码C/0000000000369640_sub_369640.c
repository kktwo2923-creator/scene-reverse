// sub_369640 at 0x369640, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369640()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xf90;
        if (x17 < 0 /* unsigned */) {
label_36968c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x27 = 0x1010;
    x20 = sp - x27;
    x20 = xzr;
    __debugbreak();
    if (x17 <= x16 /* unsigned */) {
        goto label_36968c;
    }
    x27 = 0x1010;
    x20 = sp - x27;
    x20 = xzr;
    __debugbreak();
}

