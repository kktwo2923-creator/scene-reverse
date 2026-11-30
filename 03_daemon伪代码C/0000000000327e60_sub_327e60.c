// sub_327e60 at 0x327e60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_327e60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_80 = x30;
    stack_8 = x29;
    stack_88 = x0;
    x27 = *(void*)(x0);
    x27 = x0 + 0x2d0;
    x27 += 0x10000;
    x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
    stack_60 = x5;
    x7 = *(uint64_t*)0x6e5748;
    x8 = x1 + 0x1ff;
    x8 &= -0x200;
    x9 = x5 + (x8 << 13);
    x10 = x7 + x9;
    x10 -= 1;
    x7 = xzr - x7;
    x7 &= x10;
    if (x6 < x7 /* unsigned */) {
label_327ec4:
        stack_30 = x8;
        __asm("lsl x1, x8, #0xd");
        x4 = 0x10248;
        x4 = 0x10270;
        x0 = sub_30c6d0(x0, x1, x0 + x4, x0 + x4);
        if (x0 == 0) {
            x2 += 0xa80;
            x2 = *(uint64_t*)0x6e7a80;
            x2 += 0xa78;
            x2 = *(uint64_t*)0x6e7a78;
            x2 += 0xa70;
            x2 = *(uint64_t*)0x6e7a70;
            x0 = xzr;
            x1 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x5 = x0;
            x6 = stack_88;
            x27 = x6 + 0x10000;
            x7 = *(void*)(x27 + 0x2d8);
            if (x0 != x7) {
                x27 = x6 + 0x10000;
                x0 = *(void*)(x27 + 0x2d0);
                x7 -= x0;
                if (x7 != 0) {
                    stack_50 = x1;
                    stack_48 = x7;
                    x2 += 0xa78;
                    sub_312ec0(x0, x7, x2, "heapnameheadsemalastfdmu", 4, x5);
                    x0 += 0xdc0;
                    x0 = sub_3307c0();
                    x27 = *(void*)(x0);
                    x5 = x0 + 8;
                    w6 = *(uint64_t*)0x6e55b0;
                    if (((w6 >> 0) & 1) == 0) {
                        x1 = stack_48;
                        while (true) {
                            __asm("ldaxr x2, [x5]");
                            x2 += x1;
                            __asm("stlxr w27, x2, [x5]");
                            if (x27 == 0) break;
                        }
                    } else {
                        x1 = stack_48;
                        __asm("ldaddal x1, x2, [x5]");
                        x2 += x1;
                    }
                    x0 += 0xdc0;
                    sub_330890();
                    x1 = stack_88;
                    x27 = x1 + 0x10000;
                    sub_32a9b0(x1 + 8, *(void*)(x27 + 0x2d0), stack_48);
                    x1 = stack_50;
                    x5 = stack_70;
                    x6 = stack_88;
                    x0 = stack_48;
                } else {
                    x0 = xzr;
                }
                x7 = x5;
                x27 = x6 + 0x10000;
                *(void*)(x27 + 0x2d0) = x5;
                x5 = x7 + x1;
                x27 = x6 + 0x10000;
                *(void*)(x27 + 0x2d8) = x5;
                x1 = stack_60;
                if (x1 == 0) {
                    stack_40 = x0;
                    x0 = sub_30c370(4);
                    x1 = stack_88;
                    x27 = x1 + 0x10000;
                    x2 = *(void*)(x27 + 0x2d0);
                    x2 |= (x0 << 22);
                    x2 &= -0x400000;
                    x27 = x1 + 0x10000;
                    *(void*)(x27 + 0x2d0) = x2;
                    x0 = stack_40;
                    x1 = stack_60;
                    x6 = stack_88;
                }
            } else {
                x5 = x0 + x1;
                x27 = x6 + 0x10000;
                *(void*)(x27 + 0x2d8) = x5;
                x1 = stack_60;
                x0 = xzr;
            }
            x5 = *(uint64_t*)0x6e6748;
            x27 = x6 + 0x10000;
            x8 = *(void*)(x27 + 0x2d0);
            x9 = stack_30;
            x8 += (x9 << 13);
            x8 = x5 + x8;
            x8 -= 1;
            x5 = xzr - x5;
            x7 = x5 & x8;
label_3280a0:
            stack_40 = x0;
            x27 = x6 + 0x10000;
            x0 = *(void*)(x27 + 0x2d0);
            stack_38 = x0;
            x27 = x6 + 0x10000;
            *(void*)(x27 + 0x2d0) = x7;
            x5 = x0;
            x1 = x7 - x0;
            x2 += 0xa78;
            sub_312ec0(x5, x1, x2, "BA2EM_CDPEM_BPFEM_486 '%v' Commonsha256390625headerAnswerLengthsha512 want cmd/gocryptosigned%s: %snil %Tv%d.%d%d-%d\n%w:...", 4);
            x0 += 0xdc0;
            x0 = sub_3307c0();
            x27 = *(void*)(x0);
            x5 = x0 + 8;
            w6 = *(uint64_t*)0x6e65b0;
            if (((w6 >> 0) & 1) == 0) {
                x1 = stack_58;
                while (true) {
                    __asm("ldaxr x2, [x5]");
                    x2 += x1;
                    __asm("stlxr w27, x2, [x5]");
                    if (x27 == 0) break;
                }
            } else {
                x1 = stack_58;
                __asm("ldaddal x1, x2, [x5]");
                x2 += x1;
            }
            x0 += 0xdc0;
            sub_330890();
            x1 = stack_88;
            x0 = x1 + 8;
            sub_32a9b0(x0, stack_38, stack_58);
            x1 = stack_40;
            x2 = stack_58;
            x0 = x1 + x2;
            x1 = stack_60;
            if (x1 == 0) {
                stack_40 = x0;
                x0 = sub_30c370(0x16);
                x1 = x0 & -0x2000;
                __asm("lsr x2, x1, #0xd");
                if (x2 != 0) {
                    sub_32c020(stack_68, stack_38);
                }
                x0 = stack_40;
            }
            x1 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        if (x5 <= x9 /* unsigned */) {
            x6 = x0;
            x0 = xzr;
            goto label_3280a0;
        } else {
            goto label_327ec4;
        }
    }
}

