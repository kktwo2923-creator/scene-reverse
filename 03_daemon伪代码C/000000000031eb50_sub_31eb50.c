// sub_31eb50 at 0x31eb50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31eb50()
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
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x3 = *(void*)(x0 + 0x30);
    w4 = *(void*)(x0 + 0x28);
    __asm("ubfiz x1, x4, #0x3, #0x20");
    x2 += 0xba0;
    sub_312d30(x3);
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x0 = stack_38;
        sub_36bbc0(x0, *(void*)(x0 + 0x30));
        *(void*)(x25) = x1;
    } else {
        x0 = stack_38;
    }
    *(void*)(x0 + 0x30) = xzr;
    x1 = x0 + 0x18;
    x2 = x0 + 0x20;
    x3 = x0 + 0x24;
    x4 = x0 + 16;
    *(void*)(x4) = wzr;
    *(void*)(x1) = xzr;
    *(void*)(x2) = wzr;
    *(void*)(x3) = wzr;
    *(void*)(x0 + 0x28) = wzr;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

