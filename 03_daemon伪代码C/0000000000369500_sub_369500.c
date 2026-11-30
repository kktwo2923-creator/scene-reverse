// sub_369500 at 0x369500, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369500()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x90;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    x20 = sp - 0x110;
    x20 = xzr;
    __debugbreak();
}

