// sub_30daf0 at 0x30daf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30daf0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x28 + 0x30);
    x4 = 1;
    *(void*)(x3 + 0xf0) = w4;
    x4 = *(void*)(x3 + 0xd0);
    if (x4 == 0) {
        x4 = *(uint64_t*)0x6e5820;
    } else {
        x4 = *(void*)(x4 + 0x38);
    }
    stack_60 = x1;
    stack_68 = w2;
    stack_38 = x3;
    if (x1 == 0) {
        x5 = 1;
    } else {
        x5 = *(void*)(x1 + 8);
        __asm("cset x5, eq");
    }
    stack_28 = x4;
    x0 = sub_310710(x4, x0, x5);
    x3 = 1;
    *(void*)(x0 + 0x30) = w3;
    *(void*)(x0 + 0x60) = w3;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbc0(x0, x1, x2, *(void*)(x0 + 0x98));
        *(void*)(x25) = x3;
    }
    stack_20 = x0;
    *(void*)(x0 + 0x98) = xzr;
    x1 = *(void*)(x0 + 0x18);
    x2 = *(void*)(x0 + 0x68);
    stack_30 = x2;
    stack_40 = x1;
    __asm("dmb st");
    w3 = *(uint64_t*)0x6e5aa0;
    if (((w3 >> 0) & 1) != 0) {
        x2 = x1;
        sub_31d9e0(x0, x2);
        x0 = stack_20;
        x1 = stack_40;
        x2 = stack_30;
    } else {
        w3 = *(void*)(x0 + 0x30);
        *(void*)(x0 + 0x34) = w3;
    }
    x3 = stack_28;
    x4 = *(void*)(x3);
    x4 -= x2;
    *(void*)(x3) = x4;
    if (((x4 >> 63) & 1) != 0) {
label_30dc10:
        sub_30e0f0(stack_38);
        x0 = stack_20;
        x1 = stack_40;
        x2 = stack_30;
    } else {
        x4 = *(uint64_t*)0x697468;
        x3 = *(void*)(x3 + 8);
        if (x3 != x4) {
            goto label_30dc10;
        }
    }
    x3 = stack_38;
    *(void*)(x3 + 0xf0) = wzr;
    x4 = *(void*)(x3 + 0x108);
    x5 = x4 - 1;
    *(void*)(x3 + 0x108) = w5;
    if (w4 == 1) {
        w3 = *(void*)(x28 + 0xb1);
        if (((w3 >> 0) & 1) != 0) {
            x3 = -0x522;
            *(void*)(x28 + 16) = x3;
        }
    }
    x0 = sub_316820(xzr, xzr, xzr);
    if (((w0 >> 0) & 1) != 0) {
        sub_316970(xzr, xzr, xzr);
    }
    w0 = stack_68;
    if (((w0 >> 0) & 1) == 0) {
        x2 = stack_20;
    } else {
        x2 = stack_20;
        w3 = *(void*)(x2 + 0x64);
        if (w3 != 0) {
            sub_30e000(stack_30, stack_40);
            x2 = stack_20;
        }
    }
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x28 + 0x30);
    x0 = stack_60;
    if (x0 != 0) {
        x4 = *(void*)(x0 + 8);
        if (x4 != 0) {
            x4 = *(void*)(x3 + 0xd0);
            if (x4 == 0) {
                x4 = *(uint64_t*)0x6e5820;
            } else {
                x4 = *(void*)(x4 + 0x38);
            }
            x5 = x2 + 0x98;
            *(void*)(x5) = x0;
            x5 = *(void*)(x4 + 16);
            x2 = *(void*)(x2 + 0x68);
            x2 = x5 + x2;
            *(void*)(x4 + 16) = x2;
        }
    }
    __asm("dmb st");
    x2 = *(void*)(x3 + 0x108);
    x4 = x2 - 1;
    *(void*)(x3 + 0x108) = w4;
    if (w2 == 1) {
        w2 = *(void*)(x28 + 0xb1);
        if (((w2 >> 0) & 1) != 0) {
            x2 = -0x522;
            *(void*)(x28 + 16) = x2;
        }
    }
    x0 = stack_40;
    x1 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

