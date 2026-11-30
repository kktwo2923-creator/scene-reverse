// sub_329850 at 0x329850, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_329850()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x0 += 0xb88;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6bbb90;
    x2 = *(uint64_t*)0x6bbba0;
    x27 += 0xb90;
    *(void*)(x27)[0] = xzr; *(void*)(x27)[1] = xzr;
    *(uint64_t*)0x6bbba0 = wzr;
    sub_33e830(sp + 0x18, x1, w2);
    x0 += 0xb88;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

