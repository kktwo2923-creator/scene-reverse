// sub_317060 at 0x317060, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_317060()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    x5 = *(void*)(x26 + 8)[0]; x6 = *(void*)(x26 + 8)[1];
    stack_38 = x6;
    x2 = *(void*)(x6 + 8)[0]; x3 = *(void*)(x6 + 8)[1];
    x0 = sub_339e20(xzr, *(void*)(x6), x2, x3, *(void*)(x6 + 0x18), x5);
    x5 = stack_40;
    *(void*)(x5) = x0;
    x6 = *(uint64_t*)0x6bcbd8;
    x7 = stack_38;
    x7 = *(void*)(x7 + 8);
    x7 = x0 - x7;
    x6 += x7;
    *(uint64_t*)0x6bcbd8 = x6;
    x6 = *(void*)(x5);
    x0 += 0xe00;
    sub_319c30(x0, *(void*)(x5), x2, x3, x4, x5, x6);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

