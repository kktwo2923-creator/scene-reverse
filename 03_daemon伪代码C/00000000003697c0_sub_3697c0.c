// sub_3697c0 at 0x3697c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3697c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x27 = 0xff90;
        x17 = sp - x27;
        if (x17 < 0 /* unsigned */) {
label_369810:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x20 = sp - 16;
    x20 -= 0x10000;
    x20 = xzr;
    __debugbreak();
    if (x17 <= x16 /* unsigned */) {
        goto label_369810;
    }
    x20 = sp - 16;
    x20 -= 0x10000;
    x20 = xzr;
    __debugbreak();
}

