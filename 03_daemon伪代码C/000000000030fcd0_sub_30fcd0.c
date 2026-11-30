// sub_30fcd0 at 0x30fcd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30fcd0(int64_t x0)
{
    stack_50 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        sub_365130("", 0x29);
        __halt(); /* stops here */
    } else {
        x4 = *(void*)(x0);
        if (x3 != x4) {
            sub_35cf60();
            sub_365130("ocCount == 0/memory/classes/metadata/other:bytes/sched/goroutines/running:goroutines/sched/goroutines/waiting:goroutines...", 0x24);
            sub_365130("", 0x29);
            __halt(); /* stops here */
        } else {
            w3 = *(uint64_t*)0x6e5aa0;
            if (((w3 >> 0) & 1) == 0) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                stack_58 = x0;
                stack_60 = x1;
                stack_68 = x2;
                w3 = *(void*)(x0 + 0x14);
                if (((w3 >> 4) & 1) != 0) {
                    x0 = sub_35d100();
                    x1 = stack_60;
                    x2 = stack_68;
                    x3 = x0;
                    x0 = stack_58;
                } else {
                    x3 = *(void*)(x0 + 0x20);
                }
                x4 = *(void*)(x28 + 0x30);
                x4 = *(void*)(x4 + 0xd0);
                stack_40 = x4;
                x27 = *(void*)(x4);
                x5 = xzr;
                x6 = xzr;
                while (true) {
                    x7 = *(void*)(x0 + 8);
                    if (x5 >= x7 /* unsigned */) {
                        break;
                    } else {
                        if ((x5 & 0x3f) != 0) {
                            __asm("ubfx x6, x6, #0x1, #0x1f");
                        } else {
                            w6 = *(void*)(x3);
                            x3 += 1;
                        }
                        if (((w6 >> 0) & 1) != 0) {
                            x7 = x5 + x1;
                            x8 = x5 + x2;
                            x27 = x4 + 0x550;
                            x27 += 0x2000;
                            x9 = *(void*)(x27)[0]; x10 = *(void*)(x27)[1];
                            x9 += 16;
                            if (x10 < x9 /* unsigned */) {
                                stack_30 = x8;
                                sub_330a60(x0, x1, x2, x3, x4, x5, w6, x7);
                                x0 = stack_58;
                                x1 = stack_60;
                                x2 = stack_68;
                                x3 = stack_28;
                                x4 = stack_40;
                                x5 = stack_20;
                                w6 = stack_1c;
                                x7 = stack_38;
                                x8 = stack_30;
                            }
                            x9 = *(void*)(x4 + 0x2550);
                            x10 = x9;
                            x10 += 16;
                            *(void*)(x4 + 0x2550) = x10;
                            x7 = *(void*)(x7);
                            *(void*)(x9) = x7;
                            x7 = *(void*)(x8);
                            *(void*)(x9 + 8) = x7;
                        }
                        x5 += 8;
                        continue;
                    }
                    break;
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

