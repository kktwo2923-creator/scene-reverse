// sub_317560 at 0x317560, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_317560()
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
    stack_40 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 8);
    sub_36c7b0(x0);
    x0 = stack_30;
    x1 = *(void*)(x0 + 16);
    x2 = *(uint64_t*)0x6bcbb0;
    x3 = stack_8;
    x1 = x3 - x1;
    x1 *= x2;
    x2 = *(uint64_t*)0x6bcc10;
    x2 += x1;
    *(uint64_t*)0x6bcc10 = x2;
    x2 = *(uint64_t*)0x6bcc18;
    x1 = x2 + x1;
    *(uint64_t*)0x6bcc18 = x1;
    x2 = *(void*)(x0 + 8)[0]; x3 = *(void*)(x0 + 8)[1];
    x0 = sub_339e20(xzr, *(void*)(x0), x2, x3, *(void*)(x0 + 0x18));
    x1 = *(uint64_t*)0x6bcbd8;
    x2 = stack_30;
    x2 = *(void*)(x2 + 8);
    x0 -= x2;
    x0 = x1 + x0;
    *(uint64_t*)0x6bcbd8 = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

