// setbuf @ 1400122d0

/* Library Function - Single Match
    protected: virtual class std::basic_streambuf<char,struct std::char_traits<char> > * __ptr64
   __cdecl std::basic_filebuf<char,struct std::char_traits<char> >::setbuf(char * __ptr64,__int64)
   __ptr64
   
   Library: Visual Studio 2019 Release */

basic_streambuf<char,std::char_traits<char>_> * __thiscall
std::basic_filebuf<char,std::char_traits<char>_>::setbuf
          (basic_filebuf<char,std::char_traits<char>_> *this,char *param_1,__int64 param_2)

{
  ulonglong uVar1;
  int iVar2;
  
  if ((param_1 == (char *)0x0) && (param_2 == 0)) {
    iVar2 = 4;
  }
  else {
    iVar2 = 0;
  }
  if ((*(longlong *)(this + 0x80) != 0) &&
     (uVar1 = FUN_14003503c(*(longlong *)(this + 0x80),param_1,iVar2,param_2), (int)uVar1 == 0)) {
    _Init(this,*(_iobuf **)(this + 0x80),1);
    return (basic_streambuf<char,std::char_traits<char>_> *)this;
  }
  return (basic_streambuf<char,std::char_traits<char>_> *)0x0;
}

