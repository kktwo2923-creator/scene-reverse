// sub_36b890 at 0x36b890, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
void sub_36b890()
{
    x10 = *(uint64_t*)0x6e55ac;
    if (x10 == 0) {
        return sub_3095d0(); /* tail call */
    } else {
        return sub_368f00(); /* tail call */
    }
}

