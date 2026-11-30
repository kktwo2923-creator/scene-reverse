// sub_34f170 at 0x34f170, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34f170()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 16;
        if (x17 <= x16 /* unsigned */) {
label_34f544:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_34f1ac:
    stack_48 = x28;
    w3 = *(void*)(x0 + 0xb7);
    if (((w3 >> 0) & 1) != 0) {
label_34f478:
        x1 = *(void*)(x2 + 8)[0]; x3 = *(void*)(x2 + 8)[1];
        x4 = *(void*)(x2 + 0x18)[0]; x5 = *(void*)(x2 + 0x18)[1];
        x2 = *(void*)(x2 + 0x28)[0]; x6 = *(void*)(x2 + 0x28)[1];
        stack_50[0] = x1; stack_50[1] = x3;
        stack_60[0] = x4; stack_60[1] = x5;
        stack_70[0] = x2; stack_70[1] = x6;
        x1 = stack_50;
        *(void*)(x0 + 0x68) = x1;
        x1 = stack_58;
        x0 = sub_367bd0(*(void*)(x0 + 0x40), x1);
        if (x0 != 0) {
label_34f4cc:
            stack_38 = x1;
            stack_30 = x0;
            x2 = *(void*)(x0 + 4);
            sub_352000(x1, x2);
            x2 = stack_30;
            w3 = *(void*)(x2);
            x2 = *(void*)(x2 + 4);
            x4 = 0x7cd0b7fd;
            w2 *= w4;
            sub_351f50(stack_38, x3 ^ x2);
label_34f4ac:
            x2 = stack_48;
            x2 = *(void*)(x2 + 0x30);
            x3 = 2;
            sub_365130(" section out of file range/dev/cpuset/top-app/g-others/tasksonSceneChangedSCX: load sched_ext:/sys/class/power_supply/us...", 0x20, x2, w3);
            goto label_34f4cc;
        } else {
            goto label_34f4ac;
        }
    }
    stack_80 = x0;
    x3 = *(void*)(x2 + 8)[0]; x4 = *(void*)(x2 + 8)[1];
    x5 = *(void*)(x2 + 0x18)[0]; x6 = *(void*)(x2 + 0x18)[1];
    x2 = *(void*)(x2 + 0x28)[0]; x7 = *(void*)(x2 + 0x28)[1];
    stack_50[0] = x3; stack_50[1] = x4;
    stack_60[0] = x5; stack_60[1] = x6;
    stack_70[0] = x2; stack_70[1] = x7;
    x2 = *(void*)(x28 + 0x30);
    *(void*)(x2 + 16) = xzr;
    x2 = *(void*)(x28 + 0x30);
    *(void*)(x2 + 0x28) = xzr;
    x2 = *(void*)(x28 + 0x30);
    *(void*)(x2 + 8) = xzr;
    x2 = *(void*)(x28 + 0x30);
    *(void*)(x2 + 0x18) = xzr;
    x2 = x0 + 16;
    x2 = *(void*)(x2);
    stack_40 = x2;
    xzr = x2 + 0x522;
    if (xzr == 0) {
        x3 = *(void*)(x28 + 0x30);
        x4 = *(void*)(x3 + 0x108);
        if (w4 != 0) {
            x3 = xzr;
        } else {
            x4 = *(void*)(x3 + 0xf0);
            if (w4 != 0) {
                x3 = xzr;
            } else {
                x4 = *(void*)(x3 + 0x100);
                if (x4 != 0) {
                    x3 = xzr;
                } else {
                    x4 = *(void*)(x3 + 0xd0);
                    w4 = *(void*)(x4 + 4);
                    if (w4 != 1) {
                        x3 = xzr;
                    } else {
                        x3 = *(void*)(x3 + 0xb8);
                        if (x3 == 0) {
                            x3 = xzr;
                        } else {
                            x3 += 0x90;
                            w3 = *(void*)(x3);
                            x3 &= -0x1001;
                            __asm("cset x3, ne");
                        }
                    }
                }
            }
        }
        if (((w3 >> 0) & 1) == 0) {
            x1 = *(void*)(x0);
            x1 += 0x3a0;
            x0 += 0x38;
            sub_369960(x0, x1);
            x0 = stack_80;
            x2 = stack_40;
        }
    }
    x3 = *(void*)(x0);
    if (x3 == 0) {
label_34f468:
        sub_365130("", 0x19);
        goto label_34f478;
    }
    x4 = *(void*)(x0 + 0x38);
    x3 = *(void*)(x0);
    if (x3 > x4 /* unsigned */) {
label_34f448:
        x2 = x0 + 0x90;
        sub_365130("", 0x1d, *(void*)(x2));
        goto label_34f468;
    }
    xzr = x2 + 0x522;
    if (xzr == 0) {
        x3 = stack_48;
        x3 = *(void*)(x3 + 0x30);
        x4 = *(void*)(x3);
        if (x4 == x0) {
label_34f438:
            sub_365130("invalid ELF shstrndxinvalid section size37252902984619140625missing IPv6 addressunexpected characterhttplaxcontentlength...", 0x13);
            goto label_34f448;
        }
        x4 = *(void*)(x3 + 0xd0);
        if (x4 == 0) {
            x3 = *(void*)(x3 + 0x108);
            if (w3 == 0) {
                sub_365130("rnel/ged/hal/current_freqency[ThreadRunWatch] clear run_start: %vbytes: Repeat output length overflowbytes.Reader.ReadAt...", 0x22);
                goto label_34f438;
            }
        }
        w3 = *(void*)(x0 + 0xb3);
        if (((w3 >> 0) & 1) != 0) {
            *(void*)(x0 + 0xb3) = wzr;
            sub_34f600();
            x0 = stack_80;
            x2 = stack_40;
        }
        x1 = 1;
        *(void*)(x0 + 0xdb) = w1;
        w3 = *(void*)(x0 + 0xb2);
        if (((w3 >> 0) & 1) != 0) {
            sub_33f4e0();
            x0 = stack_80;
            x1 = 1;
        }
        sub_33f150();
        x0 = stack_80;
    }
    x1 = *(void*)(x0)[0]; x2 = *(void*)(x0)[1];
    x1 = x2 - x1;
    stack_20 = x1;
    x1 += x1;
    x0 = sub_367bd0(*(void*)(x0 + 0x40), x1);
    if (x0 == 0) {
        x0 = stack_28;
    } else {
        x0 = sub_3528f0();
        __asm("sxtw x2, w0");
        x2 += 0x3a0;
        x0 = stack_80;
        x3 = *(void*)(x0 + 8);
        x4 = *(void*)(x0 + 0x38);
        x5 = stack_28;
label_34f410:
        x6 = x5 + x4;
        x6 -= x3;
        if (x6 < x2 /* unsigned */) {
label_34f40c:
            x5 += x5;
            goto label_34f410;
        }
        x0 = x5;
    }
    x3 = *(uint64_t*)0x698490;
    x4 = stack_40;
    xzr = x4 + 0x113;
    x4 = stack_20;
    __asm("csel x4, x4, x0, eq");
    if (x4 > x3 /* unsigned */) {
label_34f3ec:
        x2 = *(uint64_t*)0x698498;
        sub_365130("", 14);
        goto label_34f40c;
    }
    x5 = *(uint64_t*)0x698498;
    if (x4 > x5 /* unsigned */) {
        goto label_34f3ec;
    }
    sub_339050(stack_80, 2, 8, x3, x4);
    sub_34edb0(stack_80, stack_28);
    sub_339050(stack_80, 8, 2);
    x3 = stack_80;
    x3 += 0x38;
    sub_369960(x0, x1, x2, x3);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_90 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x2 + 0x18);
    x4 = *(void*)(x3 + 16);
    xzr = x4 + 0x4d2;
    if (xzr == 0) {
label_34f530:
        sub_365130("", 0x17);
        goto label_34f544;
    }
    x0 = *(void*)(x2 + 0xb8);
    if (x3 != x0) {
        x2 = *(void*)(x28 + 0x30);
        x27 = *(void*)(x2);
        x2 = *(void*)(x28 + 0x30);
        x27 = *(void*)(x2);
        sub_365130("", 0x24);
        goto label_34f530;
    }
    goto label_34f1ac;
}

