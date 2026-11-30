// sub_5c547c at 0x5c547c, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c547c(int64_t x0)
{
    stack_10 = x23;
    stack_20[0] = x22; stack_20[1] = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x8 += 0x250;
    w19 = *(void*)(x8 + ((int64_t)(int32_t)w0 << 2));
    if (w19 != 0) {
        __asm("sxtw x21, w0");
        __asm("lsl x22, x21, #0x2");
        *(void*)(x8 + x22) = wzr;
        sub_5cb260(w19, 0x2401, 1);
        __asm("lsl x20, x21, #0x3");
        x23 += 0xd10;
        sub_5cb290(*(void*)(x23 + x20), *(uint64_t*)0x6e2d00);
        x8 += 0xd90;
        *(void*)(x23 + x20) = xzr;
        *(void*)(x8 + x20) = xzr;
        sub_5cb270(w19);
        x19 += 0x210;
        w0 = *(void*)(x19 + x22);
        if (w0 != 0) {
            sub_5cb270();
            *(void*)(x19 + (x21 << 2)) = wzr;
        }
        x8 += 0xe10;
        *(void*)(x8 + x20) = xzr;
        x8 += 0xe90;
        *(void*)(x8 + x20) = xzr;
        x8 += 0xf10;
        *(void*)(x8 + x20) = xzr;
        x8 += 0xf90;
        *(void*)(x8 + x20) = xzr;
        x8 += 16;
        *(void*)(x8 + x20) = xzr;
        x8 += 0x90;
        *(void*)(x8 + x20) = xzr;
        x8 += 0x110;
        *(void*)(x8 + x20) = xzr;
        x8 += 0x190;
        *(void*)(x8 + x20) = xzr;
        x8 += 0x310;
        *(void*)(x8 + x20) = xzr;
    }
    x20 = stack_30[0]; x19 = stack_30[1];
    x22 = stack_20[0]; x21 = stack_20[1];
    x23 = stack_10;
    return x0;
}

