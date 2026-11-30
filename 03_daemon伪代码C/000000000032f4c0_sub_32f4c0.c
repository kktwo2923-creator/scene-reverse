// sub_32f4c0 at 0x32f4c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32f4c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32f524:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_32f4f4:
    __asm("lsl x7, x7, #0x3");
    x7 += (x7 << 1);
    x0 = -1;
    sub_32f530(x0, x0, x2, x8 + x7, x4, x5, *(void*)(x26 + 0x28));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x4 = *(void*)(x26 + 0x18)[0]; x5 = *(void*)(x26 + 0x18)[1];
    x2 = *(void*)(x26 + 8)[0]; x7 = *(void*)(x26 + 8)[1];
    x27 += 0x490;
    x8 = *(void*)(x27)[0]; x9 = *(void*)(x27)[1];
    if (x9 <= x7 /* unsigned */) {
        sub_36bea0();
        goto label_32f524;
    }
    goto label_32f4f4;
}

