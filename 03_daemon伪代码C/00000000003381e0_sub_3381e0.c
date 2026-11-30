// sub_3381e0 at 0x3381e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3381e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x20;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_a0 = x30;
    stack_8 = x29;
    x0 = 0x17;
    *(uint64_t*)0x6e6d70 = x0;
    x0 = 0x18;
    sub_359670(x0);
    sub_30b810();
    x0 = 1;
    *(uint64_t*)0x6be5b0 = w0;
    x0 = 0x170;
    *(uint64_t*)0x6be5b8 = x0;
    stack_88 = x28;
    x0 = 0x2710;
    *(uint64_t*)0x6be5d0 = w0;
    x0 = -1;
    x1 += 0x860;
    *(uint64_t*)0x6e6860 = x0;
    x0 += 0xc80;
    sub_347400();
    x0 += 0xe0;
    while (true) {
        if (x0 != 0) {
            sub_367780(x0);
            x1 = stack_78;
            x0 = *(void*)(x1 + 0x248);
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = xzr;
    while (true) {
        if (x0 < 4) {
            x1 += 0xd40;
            x2 = x1 + (x0 << 7);
            *(void*)(x2 + 8)[0] = xzr; *(void*)(x2 + 8)[1] = xzr;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = xzr;
    while (true) {
        if (x0 < 0x23) {
            x1 += 0x168;
            x1 += (x0 << 4);
            *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    sub_346d30();
    sub_30c430();
    sub_2f28f0(xzr, xzr);
    w0 = *(uint64_t*)0x6e7507;
    sub_303c40(w0);
    x0 = stack_88;
    sub_338810(*(void*)(x0 + 0x30), -1);
    sub_351d20();
    sub_35da10();
    sub_30a220();
    sub_350020();
    x0 = stack_88;
    x0 = *(void*)(x0 + 0x30);
    x27 = *(void*)(x0);
    x0 += 0x78;
    x1 = 2;
    stack_10[0] = xzr; stack_10[1] = x0;
    x0 = 8;
    sub_36c890(w0, w1);
    x0 = stack_88;
    x0 = *(void*)(x0 + 0x30);
    x0 = *(void*)(x0 + 0x78);
    sub_347780(x0);
    sub_3478a0();
    w0 = *(uint64_t*)0x6e65b6;
    if (((w0 >> 0) & 1) != 0) {
        x0 = xzr;
        x1 = xzr;
label_3385d0:
        x27 += 0x650;
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        if (x0 < x6) {
            x5 += (x0 << 4);
            x6 = *(void*)(x5)[0]; x7 = *(void*)(x5)[1];
            if (x7 >= 12) {
                stack_70 = x0;
                stack_5f = w1;
                x0 = sub_2f3790(x6, "", 12, x3, x4, x5);
                if (((w0 >> 0) & 1) == 0) {
                    x0 = stack_70;
                    w1 = stack_5f;
                } else {
                    x5 = 16;
                    x6 = stack_90;
                    *(void*)(x6 + 8) = x5;
                    w7 = *(uint64_t*)0x6e6aa0;
                    if (w7 != 0) {
                        sub_36bbc0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x6));
                        *(void*)(x25) = x7;
                    }
                    x7 = "";
                    *(void*)(x6) = x7;
                    x0 = stack_70;
                    x1 = 1;
                }
            }
label_3385cc:
            x0 += 1;
            goto label_3385d0;
        }
        if (((w1 >> 0) & 1) == 0) {
            x2 = *(uint64_t*)0x6ba660;
            x1 = x6 + 1;
            if (x2 < x1 /* unsigned */) {
                x4 += 0x60;
                sub_366eb0(x5, x1, x2, 1);
                *(uint64_t*)0x6b9660 = x2;
                w5 = *(uint64_t*)0x6e5aa0;
                if (w5 != 0) {
                    x0 = sub_36bbd0(x0, x1, *(uint64_t*)0x6b9650);
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
                }
                *(uint64_t*)0x6b9650 = x0;
                x5 = x0;
            }
            *(uint64_t*)0x6b9658 = x1;
            x0 = x1 - 1;
            x0 = x5 + (x0 << 4);
            x1 = 16;
            *(void*)(x0 + 8) = x1;
            w1 = *(uint64_t*)0x6e5aa0;
            if (w1 != 0) {
                sub_36bbc0(x0, *(void*)(x0));
                *(void*)(x25) = x1;
            }
            x1 = "";
            *(void*)(x0) = x1;
        }
    }
    sub_309340();
    sub_308180("", 7);
    sub_348020();
    sub_348170();
    sub_316550();
    x0 = sub_34dfe0(0x4000);
    x27 += 0x640;
    *(void*)(x27)[0] = x0; *(void*)(x27)[1] = x1;
    x0 += 0x3e8;
    x27 += 0x650;
    *(void*)(x27)[0] = x0; *(void*)(x27)[1] = x0;
    w0 = *(uint64_t*)0x698343;
    if (((w0 >> 0) & 1) != 0) {
        *(uint64_t*)0x698468 = xzr;
    }
    x3 = *(uint64_t*)0x6e7104;
    if (w3 != 0) {
        x4 = stack_88;
        x4 = *(void*)(x4 + 0x30);
        x3 += 7;
        __asm("sxtw x2, w3");
        stack_68 = x2;
        x0 += 0x320;
        sub_366de0(x0, x2, x2, x3, x4);
        x3 = stack_68;
        x4 = stack_80;
        x27 = x4 + 0x2e8;
        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
        w3 = *(uint64_t*)0x6e6aa0;
        if (w3 != 0) {
            x0 = sub_36bbd0(x0, x1, x2, *(void*)(x4 + 0x2e0));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x3;
        }
        *(void*)(x4 + 0x2e0) = x0;
        x3 = *(uint64_t*)0x6e7104;
        x3 += 7;
        __asm("sxtw x2, w3");
        stack_60 = x2;
        x0 += 0x320;
        sub_366de0(x0, x2);
        x3 = stack_60;
        x4 = stack_80;
        x27 = x4 + 0x2b8;
        *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
        w3 = *(uint64_t*)0x6e6aa0;
        if (w3 != 0) {
            x0 = sub_36bbd0(x0, *(void*)(x4 + 0x2b0));
            *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
        }
        *(void*)(x4 + 0x2b0) = x0;
    }
    sub_305590();
    x0 += 0x5a0;
    sub_30b8d0();
    sub_36c7b0();
    x0 = stack_8;
    x1 += 0x588;
    *(uint64_t*)0x6be588 = x0;
    sub_308180("", 10);
    sub_2f58b0(x0, x1, 10, 0x20);
    if (x1 != 0) {
label_338508:
        sub_305670(*(uint64_t*)0x6e6634);
    } else {
        if (x0 <= 0) {
            goto label_338508;
        } else {
            x1 = 1;
            *(uint64_t*)0x6be6d8 = w1;
        }
    }
    x0 = sub_342710();
    if (x0 != 0) {
        sub_365130("binder: 对端进程已死亡 (BR_DEAD_REPLY)reflect: internal error: invalid method index清理 160MHz 热点并恢复系统状态...\n传输中断: %w(已下载的文件会保留)co...", 0x2b);
        goto label_3385cc;
    }
    x0 += 0x5a0;
    sub_30bda0();
    x1 = *(uint64_t*)0x6a71e8;
    if (x1 == 0) {
        x0 = 7;
        *(uint64_t*)0x6a71e8 = x0;
        w0 = *(uint64_t*)0x6e6aa0;
        if (w0 != 0) {
            x0 = sub_36bbc0(*(uint64_t*)0x6a71e0);
            *(void*)(x25) = x0;
        }
        x0 = "";
        *(uint64_t*)0x6a71e0 = x0;
    }
    x0 = *(uint64_t*)0x6ba068;
    if (x0 == 1) {
        *(uint64_t*)0x6ba068 = xzr;
        w0 = *(uint64_t*)0x6e6aa0;
        if (w0 != 0) {
            x0 = sub_36bbc0(*(uint64_t*)0x6ba060);
            *(void*)(x25) = x0;
        }
        *(uint64_t*)0x6ba060 = xzr;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

