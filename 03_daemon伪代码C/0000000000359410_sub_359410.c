// sub_359410 at 0x359410, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359410()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3595a4:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_3594f8:
    x0 = x1 + 16;
    x0 += x2;
    x1 = stack_48;
    *(void*)(x1) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 0x18)[0]; x2 = *(void*)(x26 + 0x18)[1];
    stack_28 = x1;
    x0 = *(void*)(x26 + 8)[0]; x1 = *(void*)(x26 + 8)[1];
    stack_50 = x1;
    stack_38 = x0;
    x27 = *(void*)(x0);
    x1 = x0 + 16;
    sub_30b8d0(x0, x1, x2);
    x1 = stack_40;
    x2 = *(void*)(x1);
    x3 = stack_50;
    *(void*)(x3) = x2;
    if (x2 == 0) {
label_359514:
        x1 += 0xba8;
        x0 = sub_312ca0(0x10000, x1, "/memory.force_emptycontent://settings/tracepoint_thread.o/sched_load_balancesched_rt_runtime_usunknown hash value reflec...", 0x11);
        x4 = stack_50;
        *(void*)(x4) = x0;
        if (x0 == 0) {
            sub_365130("", 0x1a);
label_359598:
            sub_36bea0(0xfff0);
            goto label_3595a4;
        } else {
            x2 = x0 + 8;
            x3 = stack_28;
            *(void*)(x2) = x3;
            x2 = *(void*)(x4);
            x27 = *(void*)(x2);
            x2 += 16;
            x3 = stack_48;
            sub_362510(stack_40, *(void*)(x4), x2);
            sub_30bda0(stack_38);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x4 = x2 + 8;
        w5 = *(uint64_t*)0x6e65b0;
        if (((w5 >> 0) & 1) == 0) {
            x5 = stack_28;
            while (true) {
                __asm("ldaxr x6, [x4]");
                x6 += x5;
                __asm("stlxr w27, x6, [x4]");
                if (x27 == 0) break;
            }
        } else {
            x5 = stack_28;
            __asm("ldaddal x5, x6, [x4]");
            x6 += x5;
        }
        x4 = 0xfff0;
        if (x6 <= x4 /* unsigned */) {
            x1 = x6 - x5;
            sub_30bda0(stack_38, x1);
            x1 = stack_50;
            x1 = *(void*)(x1);
            x27 = *(void*)(x1);
            x2 = stack_30;
            x3 = 0xfff0;
            if (x2 >= x3 /* unsigned */) {
                goto label_359598;
            } else {
                goto label_3594f8;
            }
        } else {
            x4 = *(void*)(x3);
            x6 = stack_38;
            x7 = *(void*)(x6 + 0x18);
            *(void*)(x4) = x7;
            x4 = *(void*)(x3);
            *(void*)(x6 + 0x18) = x4;
            goto label_359514;
        }
    }
}

