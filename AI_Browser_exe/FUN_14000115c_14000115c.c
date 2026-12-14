// FUN_14000115c @ 14000115c

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14000115c(void)

{
  _iobuf *p_Var1;
  
  p_Var1 = (_iobuf *)FUN_14003392c(2);
  basic_streambuf<>((undefined8 *)&DAT_140073150);
  _DAT_140073150 = std::basic_filebuf<char,std::char_traits<char>_>::vftable;
  std::basic_filebuf<char,std::char_traits<char>_>::_Init
            ((basic_filebuf<char,std::char_traits<char>_> *)&DAT_140073150,p_Var1,0);
  atexit((_func_5014 *)&LAB_140054c18);
  return;
}

