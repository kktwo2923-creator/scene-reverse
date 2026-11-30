// sub_341cc4 at 0x341cc4, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_341cc4()
{
    if (sp <= x16 /* unsigned */) {
        sub_369b70(x0, x1, x2, x30);
        return sub_341cc0(); /* tail call */
    } else {
        stack_10 = x30;
        stack_8 = x29;
        sub_341cc0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

