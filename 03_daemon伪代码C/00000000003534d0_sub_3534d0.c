// sub_3534d0 at 0x3534d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3534d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_353530:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x2 = x0;
    x3 = x1 & 0xffffff;
    x0 = x3 | (x0 << 15);
    __asm("lsr x3, x0, #0x18");
    __asm("lsl x3, x3, #0x9");
    if (x2 != x3) {
label_35351c:
        sub_365130("tktswmt-sysrst [Sensor] EnterOnce ", 0x11);
        goto label_353530;
    }
    x2 = x0 & 0xffffff;
    if (x1 != x2) {
        goto label_35351c;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

