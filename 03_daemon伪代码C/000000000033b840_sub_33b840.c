// sub_33b840 at 0x33b840, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b840()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33b9b0:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_33b8e0:
    x1 = *(uint64_t*)0x6e5d08;
    x2 = stack_20;
    *(void*)(x2 + 0x168) = x1;
    *(uint64_t*)0x6e5d08 = x2;
    w1 = *(uint64_t*)0x6e5d10;
    if (((w1 >> 0) & 1) != 0) {
        *(uint64_t*)0x6e5d10 = wzr;
        x0 += 0xd18;
        sub_30b390();
    }
    x0 += 0xd00;
    sub_30bda0();
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x3 = x2 - 1;
    *(void*)(x1 + 0x108) = w3;
    if (w2 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_40 = x1;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    x27 = *(void*)(x28);
    x3 = x0;
    x0 = sub_33aad0(x1, x3, x2, x3, w4);
    x3 = stack_40;
    *(void*)(x0 + 0xd8) = x3;
    x3 = *(uint64_t*)0x6e5830;
    *(void*)(x0 + 0x78) = x3;
    x1 = x28;
    if (x1 == 0) {
label_33b964:
        sub_33b9d0();
        x1 = *(void*)(x28 + 0x30);
        x2 = *(void*)(x1 + 0x108);
        x3 = x2 - 1;
        *(void*)(x1 + 0x108) = w3;
        if (w2 == 1) {
            w0 = *(void*)(x28 + 0xb1);
            if (((w0 >> 0) & 1) != 0) {
                x0 = -0x522;
                *(void*)(x28 + 16) = x0;
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = *(void*)(x1 + 0x30);
        if (x1 == 0) {
            goto label_33b964;
        } else {
            stack_20 = x0;
            w2 = *(void*)(x1 + 0x288);
            if (w2 != 0) {
label_33b8c0:
                x0 += 0xd00;
                sub_30b8d0();
                w1 = *(uint64_t*)0x6e5d20;
                if (w1 == 0) {
                    sub_365130("", 0x2a);
                    goto label_33b9b0;
                } else {
                    goto label_33b8e0;
                }
            } else {
                w1 = *(void*)(x1 + 0x118);
                if (((w1 >> 0) & 1) == 0) {
                    goto label_33b964;
                } else {
                    goto label_33b8c0;
                }
            }
        }
    }
}

