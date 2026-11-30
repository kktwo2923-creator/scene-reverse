// sub_3562f0 at 0x3562f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3562f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    sub_356360(*(void*)(x0));
    x1 = stack_28;
    sub_306850(*(void*)(x1 + 8), xzr);
    x1 = stack_28;
    sub_306360(*(void*)(x1 + 8));
    x1 = stack_28;
    sub_3563e0(*(void*)(x1));
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

