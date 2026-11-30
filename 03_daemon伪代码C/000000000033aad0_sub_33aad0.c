// sub_33aad0 at 0x33aad0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33aad0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    x0 += 0xd40;
    sub_348840(x0, x1, x2);
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    *(void*)(x1 + 0x108) = w2;
    x27 = *(void*)(x28);
    stack_30 = x28;
    x1 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x1 + 0xd0);
    if (x1 == 0) {
        sub_343390(stack_68);
    }
    x1 = *(uint64_t*)0x6bd680;
    if (x1 != 0) {
        x0 += 0x5a0;
        sub_30b8d0();
        x1 = *(uint64_t*)0x6bd680;
        x0 = xzr;
        while (true) {
            stack_38 = x1;
            if (x1 == 0) {
                break;
            } else {
                x1 += 0x11c;
                w1 = *(void*)(x1);
                if (w1 != 2) {
                    stack_24 = w1;
                    stack_28 = x0;
                    w2 = *(uint64_t*)0x6bd530;
                    if (((w2 >> 0) & 1) != 0) {
label_33ad14:
                        sub_35ada0(stack_38);
                        x0 = stack_28;
                        w1 = stack_24;
                    } else {
                        x2 += 0x548;
                        w2 = *(uint64_t*)0x6bd548;
                        __asm("ubfx x2, x2, #0x0, #0x8");
                        if (w2 != 0) {
                            goto label_33ad14;
                        }
                    }
                    if (w1 == 0) {
                        x0 = &sub_33adb0;
                        x1 = sp + 0x38;
                        stack_48[0] = x0; stack_48[1] = x1;
                        x0 = sp + 0x48;
                        sub_3699f0(x0);
                        x0 = stack_28;
                    }
                    x1 = stack_38;
                    x1 = *(void*)(x1 + 0x318);
                    stack_38 = x1;
                } else {
                    x1 = stack_38;
                    x2 = *(void*)(x1 + 0x318);
                    w3 = *(uint64_t*)0x6e5aa0;
                    if (w3 != 0) {
                        x0 = sub_36bbd0(x0, x1, x2, *(void*)(x1 + 0x318));
                        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
                    }
                    *(void*)(x1 + 0x318) = x0;
                    x0 = stack_38;
                    stack_38 = x2;
                }
                x1 = stack_38;
                continue;
            }
            break;
        }
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            x0 = sub_36bbd0(x0, *(uint64_t*)0x6bd680);
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(uint64_t*)0x6bd680 = x0;
        x0 += 0x5a0;
        sub_30bda0();
    }
    x0 += 0x420;
    sub_30e0a0();
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        sub_36bbc0();
        x2 = stack_70;
        *(void*)(x25) = x2;
    } else {
        x2 = stack_70;
    }
    stack_40 = x0;
    sub_338810(x0, stack_78, x2);
    w2 = *(uint64_t*)0x697346;
    if (((w2 >> 0) & 1) == 0) {
        sub_340ab0(0x4000);
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            x1 = stack_40;
            x0 = sub_36bbd0(x0, x1, *(void*)(x1));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
        } else {
            x1 = stack_40;
        }
        *(void*)(x1) = x0;
    } else {
        sub_340ab0(-1);
        w1 = *(uint64_t*)0x6e5aa0;
        if (w1 != 0) {
            x1 = stack_40;
            x0 = sub_36bbd0(x0, x1, *(void*)(x1));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
        } else {
            x1 = stack_40;
        }
        *(void*)(x1) = x0;
    }
    x2 = *(void*)(x1);
    x27 = *(void*)(x2);
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        sub_36bbd0(x0, x1, x2, *(void*)(x2 + 0x30));
        *(void*)(x25)[0] = x1; *(void*)(x25)[1] = x3;
    }
    *(void*)(x2 + 0x30) = x1;
    x2 = stack_30;
    x3 = *(void*)(x2 + 0x30);
    x3 = *(void*)(x3 + 0xd0);
    x4 = stack_68;
    if (x4 == x3) {
        sub_3435a0();
        x1 = stack_40;
        x2 = stack_30;
    }
    x2 = *(void*)(x2 + 0x30);
    x3 = *(void*)(x2 + 0x108);
    x4 = x3 - 1;
    *(void*)(x2 + 0x108) = w4;
    if (w3 == 1) {
        w2 = *(void*)(x28 + 0xb1);
        if (((w2 >> 0) & 1) != 0) {
            x2 = -0x522;
            *(void*)(x28 + 16) = x2;
        }
    }
    x0 += 0xd40;
    sub_3489a0();
    x0 = stack_40;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

