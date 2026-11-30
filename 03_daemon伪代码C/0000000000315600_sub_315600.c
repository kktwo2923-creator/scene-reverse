// sub_315600 at 0x315600, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_315600()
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
    x0 += 0x780;
    sub_30b8d0();
    x1 = *(uint64_t*)0x6e6798;
    stack_18 = x1;
    x1 = *(uint64_t*)0x6e67a0;
    x0 += 0x780;
    sub_30bda0(x0, x1);
    x0 = stack_18;
    x1 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

