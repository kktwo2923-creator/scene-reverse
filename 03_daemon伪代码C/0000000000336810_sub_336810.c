// sub_336810 at 0x336810, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_336810()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x0 + 0x200);
    if (x1 != 0) {
        stack_28 = x0;
        x0 += 0x5e0;
        sub_30b8d0();
        x1 = stack_28;
        x2 = *(void*)(x1 + 0x200);
        x3 = *(uint64_t*)0x6ba618;
        x4 = *(uint64_t*)0x6ba5e8;
        x3 -= x4;
        *(uint64_t*)0x6ba618 = x3;
        x3 = *(uint64_t*)0x6ba600;
        *(void*)(x1 + 0x200) = xzr;
        x0 += 0x5e0;
        sub_30bda0(x0, x1, x2, x3);
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

