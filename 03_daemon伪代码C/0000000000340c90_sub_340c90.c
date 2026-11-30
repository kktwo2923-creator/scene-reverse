// sub_340c90 at 0x340c90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340c90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3411b4:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30, w4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            w4 = stack_21;
            continue;
        }
    }
label_340d3c:
    stack_48 = x0;
    x2 = *(void*)(x0 + 8);
    x3 = x2 - 0x30;
    x4 = x3;
    *(void*)(x3) = xzr;
    x2 -= 0x38;
    *(void*)(x2) = xzr;
    x2 = x0 + 0x38;
    *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
    *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
    *(void*)(x2 + 0x20)[0] = xzr; *(void*)(x2 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x38) = x4;
    x3 = &sub_36bba0;
    x3 += 4;
    *(void*)(x0 + 0x40) = x3;
    x3 = x0;
    *(void*)(x3 + 0x48) = x0;
    sub_34f560(x2, stack_68, x2, x3, x4);
    x0 = stack_70;
    x2 = *(void*)(x0 + 0x98);
    x3 = stack_78;
    x4 = stack_48;
    *(void*)(x4 + 0x118)[0] = x2; *(void*)(x4 + 0x118)[1] = x3;
    sub_3411e0();
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x2 = stack_48;
        x0 = sub_36bbd0(x0, x1, x2, *(void*)(x2 + 0x128));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
    } else {
        x2 = stack_48;
    }
    *(void*)(x2 + 0x128) = x0;
    x3 = stack_68;
    x3 = *(void*)(x3);
    *(void*)(x2 + 0x130) = x3;
    x3 = x2 + 0xdc;
    *(void*)(x3) = wzr;
    x0 = sub_357870(x2, xzr);
    if (((w0 >> 0) & 1) == 0) {
        x3 = stack_70;
        x4 = *(void*)(x3 + 0x188);
        w5 = *(uint64_t*)0x6e5aa0;
        if (w5 != 0) {
            x0 = stack_48;
            sub_36bbd0(x0, x1, x2, x3, x4, *(void*)(x0 + 0x188));
            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x5;
        } else {
            x0 = stack_48;
        }
        *(void*)(x0 + 0x188) = x4;
        x4 = stack_40;
        x5 = *(void*)(x4 + 0xb8);
        if (x5 != 0) {
            x5 = *(void*)(x5 + 0x160);
            w6 = *(uint64_t*)0x6e5aa0;
            if (w6 != 0) {
                sub_36bbd0(x0, x1, x2, x3, x4, x5, *(void*)(x0 + 0x160));
                *(void*)(x25)[0] = x5; *(void*)(x25)[1] = x6;
            }
            *(void*)(x0 + 0x160) = x5;
        }
        w5 = *(uint64_t*)0x6aa484;
        if (((w5 >> 0) & 1) != 0) {
            x5 = x0 + 0x17c;
            x6 = 2;
            *(void*)(x5) = w6;
        }
    } else {
        w3 = *(uint64_t*)0x6e55b0;
        if (((w3 >> 0) & 1) == 0) {
            x3 = 1;
            x4 += 0x5e0;
            while (true) {
                __asm("ldaxr w5, [x4]");
                x5 += x3;
                __asm("stlxr w27, w5, [x4]");
                if (x27 == 0) break;
            }
        } else {
            x3 = 1;
            x4 += 0x5e0;
            __asm("ldaddal w3, w5, [x4]");
            x5 += x3;
        }
        x0 = stack_48;
        x3 = stack_70;
        x4 = stack_40;
    }
    x5 = *(void*)(x28 + 0x30);
    x6 = *(void*)(x5 + 0x668);
    x7 = 0x5f89e29b87429bd1;
    x6 -= x7;
    x7 = -0x18fc812e5f4bd725;
    x7 ^= x6;
    __asm("umulh x8, x6, x7");
    x7 = x6 * x7;
    x7 ^= x8;
    *(void*)(x5 + 0x668) = x6;
    *(void*)(x0 + 0xbf) = w7;
    if ((w7 & 7) == 0) {
        x5 = 1;
        *(void*)(x0 + 0xbe) = w5;
    }
    x5 = *(void*)(x0)[0]; x6 = *(void*)(x0)[1];
    x5 = x6 - x5;
    x1 = stack_50;
    if (x1 == 0) {
        w6 = *(uint64_t*)0x6e55b0;
        if (((w6 >> 0) & 1) == 0) {
            x6 += 0x9e8;
            while (true) {
                __asm("ldaxr x7, [x6]");
                x7 += x5;
                __asm("stlxr w27, x7, [x6]");
                if (x27 == 0) break;
            }
        } else {
            x6 += 0x9e8;
            __asm("ldaddal x5, x7, [x6]");
            x7 += x5;
        }
    } else {
        x6 = *(void*)(x1 + 0x35b8);
        x5 = x6 + x5;
        *(void*)(x1 + 0x35b8) = x5;
        x6 = 0x1fff;
        x6 += x5;
        x7 = 0x3fff;
        if (x6 >= x7 /* unsigned */) {
            w6 = *(uint64_t*)0x6e55b0;
            if (((w6 >> 0) & 1) == 0) {
                x6 += 0x9e8;
                while (true) {
                    __asm("ldaxr x7, [x6]");
                    x7 += x5;
                    __asm("stlxr w27, x7, [x6]");
                    if (x27 == 0) break;
                }
            } else {
                x6 += 0x9e8;
                __asm("ldaddal x5, x7, [x6]");
                x7 += x5;
            }
            *(void*)(x1 + 0x35b8) = xzr;
        }
    }
    w5 = *(uint64_t*)0x6bd530;
    if (((w5 >> 0) & 1) != 0) {
        x0 = sub_3596d0();
        x3 = stack_70;
        x4 = stack_40;
        x2 = x1;
        x5 = x0;
        x0 = stack_48;
        x1 = stack_50;
    } else {
        x2 = xzr;
        x5 = xzr;
    }
    w6 = stack_80;
    if (((w6 >> 0) & 1) == 0) {
        x7 = 1;
    } else {
        w7 = stack_81;
        *(void*)(x0 + 0xb0) = w7;
        x7 = 4;
    }
    stack_30 = x2;
    stack_38 = x5;
    x8 = *(void*)(x1 + 0x180)[0]; x9 = *(void*)(x1 + 0x180)[1];
    if (x9 == x8) {
        w8 = *(uint64_t*)0x6e65b0;
        if (((w8 >> 0) & 1) == 0) {
            x8 = 16;
            x9 += 0x580;
            while (true) {
                __asm("ldaxr x10, [x9]");
                x10 += x8;
                __asm("stlxr w27, x10, [x9]");
                if (x27 == 0) break;
            }
        } else {
            x8 = 16;
            x9 += 0x580;
            __asm("ldaddal x8, x10, [x9]");
            x10 += x8;
        }
        x8 = x10 - 15;
        x9 = x10 + 1;
        *(void*)(x1 + 0x180)[0] = x8; *(void*)(x1 + 0x180)[1] = x9;
    }
    x3 = *(void*)(x1 + 0x180);
    sub_339050(x0, 6, x7, x3);
    x3 = stack_50;
    x4 = *(void*)(x3 + 0x180);
    x4 += 1;
    *(void*)(x3 + 0x180) = x4;
    x0 = stack_48;
    *(void*)(x0 + 0x1a8)[0] = xzr; *(void*)(x0 + 0x1a8)[1] = xzr;
    x1 = stack_30;
    if (x1 != 0) {
        sub_35a010(stack_38, x1, x0, *(void*)(x0 + 0x130), stack_80);
        x5 = stack_38;
        w6 = *(void*)(x5 + 0x350);
        if (w6 == 0) {
            x1 = x5 + 0x320;
            *(void*)(x1) = wzr;
        } else {
            x1 = x6 - 1;
            *(void*)(x5 + 0x350) = w1;
        }
        x1 = *(void*)(x5 + 0x108);
        x2 = x1 - 1;
        *(void*)(x5 + 0x108) = w2;
        if (w1 != 1) {
label_34112c:
            x1 = -0x522;
        } else {
            w1 = *(void*)(x28 + 0xb1);
            if (((w1 >> 0) & 1) == 0) {
                goto label_34112c;
            } else {
                x1 = -0x522;
                *(void*)(x28 + 16) = x1;
            }
        }
        x0 = stack_48;
        x3 = stack_50;
    }
    x1 = stack_70;
    w2 = *(void*)(x1 + 0xd9);
    *(void*)(x0 + 0xd9) = w2;
    w1 = *(void*)(x1 + 0xda);
    *(void*)(x0 + 0xda) = w1;
    x1 = *(void*)(x3 + 0x35e0);
    x1 += 1;
    *(void*)(x3 + 0x35e0) = x1;
    x1 = stack_40;
    x2 = *(void*)(x1 + 0x108);
    x3 = x2 - 1;
    *(void*)(x1 + 0x108) = w3;
    if (w2 == 1) {
        w1 = *(void*)(x28 + 0xb1);
        if (((w1 >> 0) & 1) != 0) {
            x1 = -0x522;
            *(void*)(x28 + 16) = x1;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    stack_68 = x0;
    stack_70 = x1;
    stack_78 = x2;
    stack_80 = w3;
    stack_81 = w4;
    if (x0 == 0) {
        sub_334430("alueselectgo: bad wakeupsemaRoot rotateRightreflect.makeFuncStubtrace: out of memorywirep: already in goinvalid request ...", 0x14);
    }
    x1 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x1 + 0x108);
    x2 += 1;
    x1 = *(void*)(x28 + 0x30);
    stack_40 = x1;
    x0 = *(void*)(x1 + 0xd0);
    x0 = sub_341630(x0, x1, w2);
    if (x0 == 0) {
        x0 = sub_340ab0(0x800);
        sub_339050(x0, xzr, 6);
        sub_337f10(stack_48);
        x0 = stack_48;
    }
    x2 = *(void*)(x0 + 8);
    if (x2 == 0) {
label_3411a0:
        sub_365130("", 0x1c);
        goto label_3411b4;
    }
    x2 = x0 + 0x90;
    w2 = *(void*)(x2);
    if (w2 != 6) {
        sub_365130("", 0x1c);
        goto label_3411a0;
    }
    goto label_340d3c;
}

