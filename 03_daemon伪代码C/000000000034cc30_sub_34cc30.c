// sub_34cc30 at 0x34cc30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34cc30()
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
    stack_40 = x30;
    stack_8 = x29;
    x0 = *(void*)(x28 + 0x30);
    stack_30 = x0;
    x0 = sp + 0x18;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 16) = xzr;
    stack_8[0] = xzr; stack_8[1] = x0;
    sub_36ccc0();
    x0 = stack_20;
    if (((w0 >> 1) & 1) != 0) {
label_34cd08:
        x1 = stack_30;
        x0 = *(void*)(x1 + 0x48);
        x27 = *(void*)(x0);
        sub_34cec0();
        x1 = 1;
        x2 = stack_30;
        *(void*)(x2 + 0x116) = w1;
    } else {
        w1 = *(uint64_t*)0x697346;
        if (((w1 >> 0) & 1) == 0) {
            goto label_34cd08;
        } else {
            x0 = *(void*)(x28 + 0x30);
            x0 = *(void*)(x0 + 0x48);
            x0 = *(void*)(x0)[0]; x1 = *(void*)(x0)[1];
            x2 = stack_30;
            *(void*)(x2 + 0x50)[0] = x0; *(void*)(x2 + 0x50)[1] = x1;
            x0 = *(void*)(x28 + 0x30);
            x0 = *(void*)(x0 + 0x48);
            x0 = *(void*)(x0 + 16);
            *(void*)(x2 + 0x60) = x0;
            x0 = *(void*)(x28 + 0x30);
            x0 = *(void*)(x0 + 0x48);
            x0 = *(void*)(x0 + 0x18);
            *(void*)(x2 + 0x68) = x0;
            x0 = *(void*)(x28 + 0x30);
            x0 = *(void*)(x0 + 0x48);
            x0 = *(void*)(x0 + 0x80);
            *(void*)(x2 + 0x70) = x0;
            x0 = stack_18;
            x1 = *(void*)(x28 + 0x30);
            x1 = *(void*)(x1 + 0x48);
            *(void*)(x1) = x0;
            x1 = *(void*)(x28 + 0x30);
            x1 = *(void*)(x1 + 0x48);
            x3 = stack_28;
            x3 = x0 + x3;
            *(void*)(x1 + 8) = x3;
            x1 = *(void*)(x28 + 0x30);
            x1 = *(void*)(x1 + 0x48);
            x0 += 0x3a0;
            *(void*)(x1 + 16) = x0;
            x1 = *(void*)(x28 + 0x30);
            x1 = *(void*)(x1 + 0x48);
            *(void*)(x1 + 0x18) = x0;
            *(void*)(x2 + 0x116) = wzr;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

