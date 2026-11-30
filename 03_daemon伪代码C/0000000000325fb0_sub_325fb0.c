// sub_325fb0 at 0x325fb0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325fb0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_326034:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_325ff8:
    stack_20 = x0;
    x0 += 0x18;
    x3 = x1 + 0x18;
    __asm("lsl x2, x4, #0x3");
    sub_36c0b0(x0, x3 + (x2 << 3));
    sub_325ed0(stack_38);
    x0 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    sub_325c40(x0);
    x1 = stack_38;
    x2 = *(void*)(x1 + 16);
    x3 = x2 + ((uint64_t)x2 >> 63);
    __asm("asr x4, x3, #0x1");
    x2 -= ((int64_t)x3 >> 1);
    *(void*)(x1 + 16) = x2;
    *(void*)(x0 + 16) = x4;
    x2 = *(void*)(x1 + 16);
    if (x2 >= 0xfd /* unsigned */) {
        sub_36bea0(0xfd);
        goto label_326034;
    }
    goto label_325ff8;
}

