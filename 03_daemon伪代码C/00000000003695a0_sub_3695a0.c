// sub_3695a0 at 0x3695a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3695a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x390;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    x20 = sp - 0x410;
    x20 = xzr;
    __debugbreak();
}

